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

import { TestBed } from '@angular/core/testing';
import { TranslocoTestingModule } from '@jsverse/transloco';
import { App } from './app';
import de from '../../public/i18n/de.json';

describe('App', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        App,
        TranslocoTestingModule.forRoot({
          langs: { de },
          translocoConfig: { availableLangs: ['de', 'en'], defaultLang: 'de' },
          preloadLangs: true,
        }),
      ],
    }).compileComponents();
  });

  it('should create the app', () => {
    // given
    // Nothing to prepare, the testing module is configured in beforeEach

    // when
    const fixture = TestBed.createComponent(App);

    // then
    expect(fixture.componentInstance).toBeTruthy();
  });

  it('should render the translated title', async () => {
    // given
    const fixture = TestBed.createComponent(App);

    // when
    await fixture.whenStable();

    // then
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('h1')?.textContent).toContain('Wir heiraten!');
  });
});
