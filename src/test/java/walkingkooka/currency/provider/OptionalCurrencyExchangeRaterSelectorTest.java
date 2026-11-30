/*
 * Copyright 2026 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.currency.provider;

import org.junit.jupiter.api.Test;
import walkingkooka.CanBeEmptyTesting;
import walkingkooka.HashCodeEqualsDefinedTesting2;
import walkingkooka.ToStringTesting;
import walkingkooka.reflect.PublicClassTesting;

import static org.junit.jupiter.api.Assertions.assertThrows;

public final class OptionalCurrencyExchangeRaterSelectorTest implements PublicClassTesting<OptionalCurrencyExchangeRaterSelector>,
    HashCodeEqualsDefinedTesting2<OptionalCurrencyExchangeRaterSelector>,
    ToStringTesting,
    CanBeEmptyTesting,
    HasOptionalCurrencyExchangeRaterSelectorTesting {

    // with.............................................................................................................

    @Test
    public void testWithNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> OptionalCurrencyExchangeRaterSelector.with(null)
        );
    }

    // hashCode/equals..................................................................................................

    @Test
    public void testEqualsDifferent() {
        this.checkNotEquals(
            OptionalCurrencyExchangeRaterSelector.with(OPTIONAL_DIFFERENT_CURRENCY_EXCHANGE_RATER_SELECTOR)
        );
    }

    @Override
    public OptionalCurrencyExchangeRaterSelector createObject() {
        return OptionalCurrencyExchangeRaterSelector.with(OPTIONAL_CURRENCY_EXCHANGE_RATER_SELECTOR);
    }

    // toString.........................................................................................................

    @Test
    public void testToString() {
        this.toStringAndCheck(
            this.createObject(),
            "test-currency-exchange-rater-111"
        );
    }

    @Test
    public void testToStringWithEmpty() {
        this.toStringAndCheck(
            OptionalCurrencyExchangeRaterSelector.EMPTY,
            ""
        );
    }

    // CanBeEmpty.......................................................................................................

    @Test
    public void testIsEmptyWithEmpty() {
        this.isEmptyAndCheck(
            OptionalCurrencyExchangeRaterSelector.EMPTY,
            true
        );
    }

    @Test
    public void testIsEmptyWithCurrency() {
        this.isEmptyAndCheck(
            OptionalCurrencyExchangeRaterSelector.with(OPTIONAL_CURRENCY_EXCHANGE_RATER_SELECTOR),
            false
        );
    }

    // class............................................................................................................

    @Override
    public Class<OptionalCurrencyExchangeRaterSelector> type() {
        return OptionalCurrencyExchangeRaterSelector.class;
    }
}
