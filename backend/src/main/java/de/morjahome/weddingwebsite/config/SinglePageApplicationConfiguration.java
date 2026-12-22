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

import java.io.IOException;

import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

/**
 * Serves the built frontend and forwards routes of the frontend to its {@code index.html}, so that the Angular router
 * can handle them when a page is loaded directly.
 *
 * @see SecurityConfiguration
 */
@Configuration
public class SinglePageApplicationConfiguration implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**").addResourceLocations("classpath:/static/").resourceChain(true)
                .addResolver(new IndexFallbackResourceResolver());
    }

    private static class IndexFallbackResourceResolver extends PathResourceResolver {

        @Override
        protected @Nullable Resource getResource(String resourcePath, Resource location) throws IOException {
            Resource resource = super.getResource(resourcePath, location);
            if (resource != null || !isRouteOfFrontend(resourcePath)) {
                return resource;
            }
            return super.getResource("index.html", location);
        }

        private static boolean isRouteOfFrontend(String resourcePath) {
            return !(isInside(resourcePath, "api") || isInside(resourcePath, "actuator") || resourcePath.contains("."));
        }

        private static boolean isInside(String resourcePath, String directory) {
            return resourcePath.equals(directory) || resourcePath.startsWith(directory + "/");
        }
    }
}
