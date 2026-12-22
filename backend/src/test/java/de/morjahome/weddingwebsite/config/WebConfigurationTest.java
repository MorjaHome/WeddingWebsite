/*
 * Copyright (C) 2026 The WeddingWebsite Contributors
 *
 * This file is part of WeddingWebsite.
 *
 * WeddingWebsite is free software: you can redistribute it and/or modify it under the terms of the
 * GNU General Public License as published by the Free Software Foundation, either version 3 of the License,
 * or (at your option) any later version.
 *
 * WeddingWebsite is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 * the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public
 * License for more details.
 *
 * You should have received a copy of the GNU General Public License along with WeddingWebsite.
 * If not, see <https://www.gnu.org/licenses/>.
 */

package de.morjahome.weddingwebsite.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;

/**
 * Tests which requests the {@link SecurityConfiguration} permits and how the {@link SinglePageApplicationConfiguration}
 * serves the frontend. It is a slice test of the web layer without a database. The files in
 * {@code src/test/resources/static} stand in for the built frontend.
 */
@WebMvcTest
@Import({SecurityConfiguration.class, SinglePageApplicationConfiguration.class})
class WebConfigurationTest {

    @Autowired
    private MockMvcTester mockMvc;

    @ParameterizedTest
    @ValueSource(strings = {"/rsvp", "/rsvp/edit"})
    void shouldReturnIndexWhenRouteOfFrontendIsRequested(String path) {
        // given
        // Nothing to prepare, src/test/resources/static contains the index.html file

        // when
        MvcTestResult result = mockMvc.get().uri(path).exchange();

        // then
        assertThat(result).hasStatusOk().bodyText().contains("<title>Test</title>");
    }

    @Test
    void shouldReturnFileWhenFileExists() {
        // given
        // Nothing to prepare, src/test/resources/static contains the test.js file

        // when
        MvcTestResult result = mockMvc.get().uri("/test.js").exchange();

        // then
        assertThat(result).hasStatusOk().bodyText().contains("console.log");
    }

    @ParameterizedTest
    @ValueSource(strings = {"/missing.js", "/api", "/api/missing", "/actuator", "/actuator/missing"})
    void shouldReturnNotFoundWhenPathIsNoFileAndNoRouteOfFrontend(String path) {
        // given
        // The request is logged in, so that the security configuration does not reject it first

        // when
        MvcTestResult result = mockMvc.get().uri(path).with(user("host")).exchange();

        // then
        assertThat(result).hasStatus(HttpStatus.NOT_FOUND);
    }

    @ParameterizedTest
    @ValueSource(strings = {"/api/missing", "/actuator/info"})
    void shouldRequireLoginWhenApiOrActuatorIsRequested(String path) {
        // given
        // Nothing to prepare, the request contains no login

        // when
        MvcTestResult result = mockMvc.get().uri(path).exchange();

        // then
        assertThat(result).hasStatus(HttpStatus.UNAUTHORIZED);
    }
}
