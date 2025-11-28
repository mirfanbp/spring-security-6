package com.fando.spring.security.controller.ProductController.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping
    public String welcome() {
        return "Welcome to Spring Security 6";
    }

    /*
     * http://localhost:8080/logout
     *
     * <!DOCTYPE html>
     * <html lang="en">
     *   <head>
     *     <meta charset="utf-8">
     *     <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
     *     <meta name="description" content="">
     *     <meta name="author" content="">
     *     <title>Confirm Log Out?</title>
     *     <link href="/default-ui.css" rel="stylesheet" />
     *   </head>
     *   <body>
     *     <div class="content">
     *       <form class="logout-form" method="post" action="/logout">
     *         <h2>Are you sure you want to log out?</h2>
     *
     *         <input name="_csrf" type="hidden" value="D7AyAj9g8TD5NqLI_XeTn6oi_MKHUFR8O6hJPmxb5DExQgj9boUCNwlXlAXUApCsxVqnr5IR0aO-NjZRWJl-CFVo01ADID2b" />
     *
     *         <button class="primary" type="submit">Log Out</button>
     *       </form>
     *     </div>
     *   </body>
     * </html>
     */
    @GetMapping("/csrf")
    public CsrfToken csrf(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }
}
