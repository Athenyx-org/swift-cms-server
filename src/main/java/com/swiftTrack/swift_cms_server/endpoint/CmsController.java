package com.swiftTrack.swift_cms_server.endpoint;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/cms")
public class CmsController {

    @PostMapping(value = "/orders", consumes = "application/xml", produces = "application/xml")
    public String processOrder(@RequestBody String xmlRequest) {
        System.out.println("➡️ Received XML in CMS:\n" + xmlRequest);

        String response = "<CmsResponse>" +
                "<status>SUCCESS</status>" +
                "<message>Order processed by CMS</message>" +
                "</CmsResponse>";

        System.out.println("📤 CMS Server responding with XML:\n" + response);

        String adapterUrl = "http://localhost:8083/adapter/response";
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_XML);
        HttpEntity<String> entity = new HttpEntity<>(response, headers);
        try {
            String adapterResponse = restTemplate.postForObject(adapterUrl, entity, String.class);
            System.out.println("------ Forwarded to adapter, Adapter replies: " + adapterResponse);
        } catch (Exception e) {
            System.out.println("------ Failed to forward response to adapter: " + e.getMessage());
        }


        return response;
    }

}
