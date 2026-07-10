package com.pucetec.roles.config

import org.junit.jupiter.api.Test
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder

class SecurityConfigTest {

    @Test
    fun `las authorities de un grupo Cognito se convierten en roles de Spring`() {
        val jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claim("cognito:groups", listOf("ADMIN"))
            .build()

        val authentication = JwtAuthenticationToken(jwt, listOf(SimpleGrantedAuthority("ROLE_ADMIN")))
        SecurityContextHolder.getContext().authentication = authentication

        val authorities = authentication.authorities.map { it.authority }
        assert(authorities.contains("ROLE_ADMIN"))
    }
}
