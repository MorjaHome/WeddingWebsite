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

package de.morjahome.weddingwebsite;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

/**
 * Tests that the application starts with all its configuration. It requires Docker for the database provided by the
 * {@link TestcontainersConfiguration}.
 */
@Import(TestcontainersConfiguration.class)
@SpringBootTest
class WeddingWebsiteApplicationIT {

    @Test
    void shouldStartApplicationWhenDatabaseIsAvailable() {
        // Nothing to assert yet: the test passes if the application starts with the database
    }

}
