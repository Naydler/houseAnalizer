package com.analizer.houseAnalizer.service;
import com.analizer.houseAnalizer.entity.House;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.Instant;
import java.util.List;


@Service
public class IdealistaService {

    @Value("${idealista.api.key}")
    private String apiKey;

    @Value("${idealista.api.secret}")
    private String apiSecret;

    @Value("${idealista.api.token.url}")
    private String tokenUrl;

    @Value("${idealista.api.search.url}")
    private String searchUrl;

    private String token;
    private Instant tokenExpiry;

    private final RestTemplate restTemplate;

    public IdealistaService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getToken() {
        if (token == null || Instant.now().isAfter(tokenExpiry)) {
            requestNewToken();
        }
        return token;
    }

    private void requestNewToken() {
        // POST a tokenUrl con apiKey y apiSecret
        // Guardar token y tokenExpiry
    }

    public List<House> searchHouses(String center, String propertyType, int distance) {
        String bearer = getToken();
        // POST a searchUrl con Authorization: Bearer {token} y parámetros
        // Mapear JSON a List<House>
    }
}
