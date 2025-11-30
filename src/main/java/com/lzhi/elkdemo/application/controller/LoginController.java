package com.lzhi.elkdemo.application.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for handling authentication-related HTTP requests.
 * 
 * <p>This controller provides endpoints for user authentication operations.
 * All endpoints are prefixed with the base path "/login".
 * 
 * <p>The controller uses SLF4J for logging, which is automatically provided
 * by the {@code @Slf4j} annotation from Lombok.
 * 
 * <p><b>Security Note:</b> The current implementation passes credentials as
 * query parameters, which is not secure for production use. Consider using
 * POST requests with request bodies and proper authentication mechanisms.
 * 
 * @author ELK Demo Team
 * @version 0.0.1-SNAPSHOT
 * @since 1.0
 * @see RestController
 * @see RequestMapping
 */
@RestController
@RequestMapping("/login")
@Slf4j
public class LoginController {

    /**
     * Processes a user login request.
     * 
     * <p>This endpoint accepts user credentials as query parameters and returns
     * a login success message. The endpoint does not perform actual authentication
     * validation in the current implementation.
     * 
     * <p><b>HTTP Method:</b> GET
     * <p><b>Full Path:</b> /login/login
     * 
     * <p><b>Example Request:</b>
     * <pre>{@code
     * GET /login/login?user=john.doe&pwd=secret123
     * }</pre>
     * 
     * <p><b>Example Response:</b>
     * <pre>{@code
     * john.doelogin succeed.
     * }</pre>
     * 
     * @param user The username for authentication. Must not be null or empty.
     *             This parameter is required and will result in a 400 Bad Request
     *             if not provided.
     * 
     * @param pwd The password for authentication. Must not be null or empty.
     *            This parameter is required and will result in a 400 Bad Request
     *            if not provided.
     * 
     * @return A string containing the username concatenated with "login succeed."
     *         Format: "{username}login succeed."
     * 
     * @throws org.springframework.web.bind.MissingServletRequestParameterException
     *         If either {@code user} or {@code pwd} parameter is missing from the request.
     *         This results in a 400 Bad Request HTTP status.
     * 
     * @see GetMapping
     * @see RequestParam
     * 
     * @implNote The current implementation does not validate credentials against
     *           any authentication service. It simply returns a success message
     *           for any provided username and password combination.
     */
    @GetMapping("/login")
    public String login(@RequestParam("user") String user,
                        @RequestParam("pwd") String pwd){
        return user + "login succeed.";
    }
}
