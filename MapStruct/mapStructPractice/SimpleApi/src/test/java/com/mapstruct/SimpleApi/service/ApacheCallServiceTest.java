package com.mapstruct.SimpleApi.service;

import com.mapstruct.SimpleApi.finazon.exception.FailedToFetchDataException;
import com.mapstruct.SimpleApi.finazon.service.ApacheCallService;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


public class ApacheCallServiceTest {

    @Mock
    private CloseableHttpClient httpClient;

    @Mock
    private CloseableHttpResponse httpResponse;
    @Mock
    HttpEntity entity;
    @Mock
    private StatusLine statusLine;

    @BeforeEach
    public void setUp() {
        httpResponse = Mockito.mock(CloseableHttpResponse.class);
        // Mock HttpEntity
        entity = Mockito.mock(HttpEntity.class);
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testHttpCallHelper_Success() throws Exception {
        // Arrange
        String url = "http://www.example.com";
        String expectedResponse = "{\"data\":\"some response\"}";
        InputStream inputStream = new ByteArrayInputStream(expectedResponse.getBytes());

        when(httpClient.execute(any(HttpGet.class))).thenReturn( httpResponse);
        when(httpResponse.getStatusLine()).thenReturn(statusLine);
        when(statusLine.getStatusCode()).thenReturn(200);
        when(httpResponse.getEntity()).thenReturn(entity);
//        when(EntityUtils.toString(httpResponse.getEntity())).thenReturn(expectedResponse);
        when(entity.getContent()).thenReturn(inputStream);

//        ApacheCallService apacheCallService = new ApacheCallService(HttpClients::createDefault);
        // Act
//        String result = apacheCallService.httpCallHelper(url);

        // Assert
//        assertNotNull(result);
//        assertEquals(expectedResponse, result);

        // Verify that HttpClient's execute method was called
//        verify(httpClient).execute(any(HttpGet.class));
//        verify(statusLine).getStatusCode();
//        verify(httpResponse).getEntity();
    }

//    @Test
//    public void testHttpCallHelper_Failure() throws Exception {
//        // Arrange
//        String url = "http://example.com";
//
//        when(httpClient.execute(any(HttpGet.class))).thenReturn((CloseableHttpResponse) httpResponse);
//        when(httpResponse.getStatusLine()).thenReturn(statusLine);
//        when(statusLine.getStatusCode()).thenReturn(500);
//
//        // Act & Assert
//        Exception exception = assertThrows(FailedToFetchDataException.class, () -> {
//            apacheCallService.httpCallHelper(url);
//        });
//
//        assertEquals("Error Receiving Data From API", exception.getMessage());
//
//        // Verify that HttpClient's execute method was called
//        verify(httpClient).execute(any(HttpGet.class));
//        verify(statusLine).getStatusCode();
//    }
}
