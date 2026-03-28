package com.example.msa_02_bff.service;

import com.example.msa_02_bff.model.User;
import com.example.msa_02_bff.model.Order;
import com.example.msa_02_bff.model.UserAggregated;
import lombok.RequiredArgsConstructor;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class BffService {
    private final CloseableHttpClient httpClient;
    private final ObjectMapper objectMapper;

    public BffService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;

        this.httpClient = HttpClientBuilder.create()
                .setUserAgent("Local Network Agent")
                .setDefaultRequestConfig(RequestConfig.custom()
                        .setConnectTimeout(5000)
                        .setSocketTimeout(30000)
                        .setRedirectsEnabled(false)
                        .build())
                .build();

    }

    public UserAggregated getUserAggregated (String userId) throws IOException {
        User user = fetchUser(userId);
        List<Order> orders = fetchOrders(userId);
        return new UserAggregated(user, orders);
    }
    private User fetchUser(String userId) throws IOException {
        String url = "http://localhost:8081/api/users/" + userId;
        HttpGet request = new HttpGet(url);
        CloseableHttpResponse response = httpClient.execute(request);

        InputStream bodyStream = response.getEntity().getContent();
        String body = new String(bodyStream.readAllBytes(), StandardCharsets.UTF_8);

        response.close();
        // httpClient.close();

        /*
        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to fetch user. Status code: " + response.statusCode());
        }
        */
        return objectMapper.readValue(body, User.class);
    }
    private List<Order> fetchOrders(String userId) throws IOException {
        String url = "http://localhost:8082/api/orders/by-user/" + userId;
        HttpGet request = new HttpGet(url);
        CloseableHttpResponse response = httpClient.execute(request);

        InputStream bodyStream = response.getEntity().getContent();
        String body = new String(bodyStream.readAllBytes(), StandardCharsets.UTF_8);

        response.close();
        // httpClient.close();

        return objectMapper.readValue(body, new TypeReference<List<Order>>() {});
    }
}
