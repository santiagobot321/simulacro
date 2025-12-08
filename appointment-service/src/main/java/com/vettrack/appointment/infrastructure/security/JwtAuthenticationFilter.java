package com.vettrack.appointment.infrastructure.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro de autenticación JWT que se ejecuta una vez por cada solicitud HTTP.
 * Este filtro intercepta las solicitudes, extrae el token JWT del encabezado
 * de autorización, lo valida y establece la autenticación en el contexto de seguridad de Spring.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Component // Marca la clase como un componente de Spring.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    // Inyección del proveedor de tokens JWT para validar tokens y extraer información.
    private final JwtTokenProvider tokenProvider;
    // Inyección del servicio de detalles de usuario para cargar los detalles del usuario.
    private final UserDetailsService userDetailsService;

    /**
     * Implementación del método de filtrado que se ejecuta para cada solicitud.
     *
     * @param request La solicitud HTTP entrante.
     * @param response La respuesta HTTP saliente.
     * @param filterChain La cadena de filtros para continuar el procesamiento de la solicitud.
     * @throws ServletException Si ocurre un error específico de servlet.
     * @throws IOException Si ocurre un error de E/S.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        try {
            // Intenta obtener el token JWT del encabezado de la solicitud.
            String jwt = getJwtFromRequest(request);

            // Si se encuentra un token y es válido...
            if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt)) {
                // Extrae el nombre de usuario del token.
                String username = tokenProvider.getUsernameFromJWT(jwt);

                // Carga los detalles del usuario (incluyendo roles/autoridades).
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                
                // Crea un objeto de autenticación para el usuario.
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                
                // Establece detalles adicionales de la autenticación (ej. dirección IP del cliente).
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Establece el objeto de autenticación en el contexto de seguridad de Spring.
                // Esto indica que el usuario está autenticado para la solicitud actual.
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception ex) {
            // Loggea cualquier error que ocurra durante el proceso de autenticación JWT.
            logger.error("Could not set user authentication in security context", ex);
        }

        // Continúa con el siguiente filtro en la cadena.
        filterChain.doFilter(request, response);
    }

    /**
     * Extrae el token JWT del encabezado "Authorization" de la solicitud HTTP.
     * Se espera que el token tenga el formato "Bearer <token>".
     *
     * @param request La solicitud HTTP.
     * @return El token JWT como una cadena, o `null` si no se encuentra o no tiene el formato correcto.
     */
    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        // Verifica si el encabezado "Authorization" existe y comienza con "Bearer ".
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7); // Extrae la parte del token después de "Bearer ".
        }
        return null;
    }
}
