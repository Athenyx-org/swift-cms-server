package com.swiftTrack.swift_cms_server.endpoint;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

        return response;
    }

}
