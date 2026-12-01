package com.arjang

import org.springframework.web.client.RestClient

class HomeController {

    // Create a reusable RestClient instance
    private final RestClient restClient = RestClient.create()

    def index() {
        String buildInfoContent = ""
        try {
            buildInfoContent = restClient.get()
                    .uri("http://localhost:8081/example1/buildinfo")
                    .retrieve()
                    .body(String.class)
        } catch (Exception e) {
            log.error("Failed to fetch buildinfo", e)
            buildInfoContent = "Build info unavailable"
        }

        // Pass the fetched string into the GSP model
//        [buildInfo: buildInfoContent]
        render(view: '/index', model: [message: 'Hello Grails 8 --------', buildInfo: buildInfoContent])
    }
}
