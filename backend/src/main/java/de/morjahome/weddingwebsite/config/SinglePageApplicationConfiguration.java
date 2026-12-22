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

    /**
     * Serves every path that no controller handles from {@code classpath:/static/}, where the built frontend is
     * located, and resolves it with the {@link IndexFallbackResourceResolver}.
     *
     * @param registry the registry of the resource handlers provided by Spring MVC
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**").addResourceLocations("classpath:/static/").resourceChain(true)
                .addResolver(new IndexFallbackResourceResolver());
    }

    /**
     * Resolves files of the frontend and falls back to its {@code index.html} for routes of the frontend. It is nested,
     * as it is only used by this configuration and has no meaning on its own.
     */
    private static class IndexFallbackResourceResolver extends PathResourceResolver {

        /**
         * Returns the requested file if it exists. Otherwise, it returns the {@code index.html} for a route of the
         * frontend, so that the Angular router handles it, and {@code null} for every other path, which results in a
         * {@code 404}.
         *
         * @param resourcePath the requested path relative to the location, without a leading slash
         * @param location the location of the files of the frontend
         * @return the requested file, the {@code index.html} or {@code null} if neither applies or exists
         * @throws IOException if the file cannot be accessed
         */
        @Override
        protected @Nullable Resource getResource(String resourcePath, Resource location) throws IOException {
            Resource resource = super.getResource(resourcePath, location);
            if (resource != null || !isRouteOfFrontend(resourcePath)) {
                return resource;
            }
            return super.getResource("index.html", location);
        }

        /**
         * Checks whether a path that is not a file can be a route of the frontend. Paths of the API and the actuator
         * are excluded, so that they return {@code 404} instead of the frontend, as are paths that look like a file.
         *
         * @param resourcePath the requested path relative to the location, without a leading slash
         * @return {@code true} if the path can be a route of the frontend
         */
        private static boolean isRouteOfFrontend(String resourcePath) {
            return !(isInside(resourcePath, "api") || isInside(resourcePath, "actuator") || resourcePath.contains("."));
        }

        /**
         * Checks whether a path is the given directory itself or lies below it. Unlike a check of the prefix only, it
         * does not match other paths that start with the same name, e.g. {@code apis} for {@code api}.
         *
         * @param resourcePath the requested path relative to the location, without a leading slash
         * @param directory the name of the directory without slashes
         * @return {@code true} if the path is the directory or lies below it
         */
        private static boolean isInside(String resourcePath, String directory) {
            return resourcePath.equals(directory) || resourcePath.startsWith(directory + "/");
        }
    }
}
