package com.corpAction.exception.handler;

import com.corpAction.exception.exception.BusinessException;
import com.corpAction.exception.exception.DuplicateResourceException;
import com.corpAction.exception.exception.ResourceNotFoundException;
import com.corpAction.exception.model.ApiErrorResponse;

import jakarta.servlet.http.HttpServletRequest;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @RestController
    static class TestController {

        @GetMapping("/test/users/{id}")
        public String getUser(@PathVariable("id") Long id) {

            throw new ResourceNotFoundException("User", id);
        }
    }

    @Test
    void shouldConvertExceptionIntoHttpResponse() throws Exception {

        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(new TestController())
                .setControllerAdvice(handler)
                .build();

        mockMvc.perform(get("/test/users/101"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.errorCode").value("RESOURCE_NOT_FOUND"))
                .andExpect(jsonPath("$.message")
                        .value("User not found with ID: 101"))
                .andExpect(jsonPath("$.path").value("/test/users/101"))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void shouldReturn404WhenResourceNotFound() {

        HttpServletRequest request = mock(HttpServletRequest.class);

        when(request.getRequestURI()).thenReturn("/api/users/101");

        ResourceNotFoundException exception =
                new ResourceNotFoundException("User", 101);

        ResponseEntity<ApiErrorResponse> response =
                handler.handleResourceNotFound(exception, request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());

        assertNotNull(response.getBody());

        assertEquals(404, response.getBody().getStatus());

        assertEquals(
                "RESOURCE_NOT_FOUND",
                response.getBody().getErrorCode()
        );

        assertEquals(
                "User not found with ID: 101",
                response.getBody().getMessage()
        );

        assertEquals(
                "/api/users/101",
                response.getBody().getPath()
        );
    }

    @Test
    void shouldReturn400WhenBusinessExceptionOccurs() {

        HttpServletRequest request = mock(HttpServletRequest.class);

        when(request.getRequestURI()).thenReturn("/api/payments");

        BusinessException exception =
                new BusinessException(
                        "INSUFFICIENT_BALANCE",
                        "Insufficient account balance"
                );

        ResponseEntity<ApiErrorResponse> response =
                handler.handleBusinessException(exception, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        assertNotNull(response.getBody());

        assertEquals(400, response.getBody().getStatus());

        assertEquals(
                "INSUFFICIENT_BALANCE",
                response.getBody().getErrorCode()
        );

        assertEquals(
                "Insufficient account balance",
                response.getBody().getMessage()
        );
    }
    @Test
    void shouldReturn409WhenDuplicateResourceOccurs() {

        HttpServletRequest request = mock(HttpServletRequest.class);

        when(request.getRequestURI()).thenReturn("/api/users");

        DuplicateResourceException exception =
                new DuplicateResourceException(
                        "User",
                        "email",
                        "user@example.com"
                );

        ResponseEntity<ApiErrorResponse> response =
                handler.handleDuplicateResource(exception, request);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());

        assertNotNull(response.getBody());

        assertEquals(409, response.getBody().getStatus());

        assertEquals(
                "DUPLICATE_RESOURCE",
                response.getBody().getErrorCode()
        );
    }
    @Test
    void shouldReturn500WhenUnexpectedExceptionOccurs() {

        HttpServletRequest request = mock(HttpServletRequest.class);

        when(request.getRequestURI()).thenReturn("/api/users");

        when(request.getMethod()).thenReturn("GET");

        Exception exception =
                new RuntimeException("Database connection failed");

        ResponseEntity<ApiErrorResponse> response =
                handler.handleGenericException(exception, request);

        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR,
                response.getStatusCode()
        );

        assertNotNull(response.getBody());

        assertEquals(500, response.getBody().getStatus());

        assertEquals(
                "INTERNAL_SERVER_ERROR",
                response.getBody().getErrorCode()
        );

        assertEquals(
                "An unexpected error occurred",
                response.getBody().getMessage()
        );
    }
}