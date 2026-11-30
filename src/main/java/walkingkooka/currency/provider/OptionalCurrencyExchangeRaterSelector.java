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

import walkingkooka.CanBeEmpty;
import walkingkooka.Cast;
import walkingkooka.HasValue;

import java.util.Objects;
import java.util.Optional;

/**
 * A typed {@link Optional} necessary because generic types are lost in java.
 * This class is intended to be a target when converting a cell to a {@link CurrencyExchangeRaterSelector} to patch cells.
 */
public final class OptionalCurrencyExchangeRaterSelector implements HasValue<Optional<CurrencyExchangeRaterSelector>>,
    CanBeEmpty {

    public final static OptionalCurrencyExchangeRaterSelector EMPTY = new OptionalCurrencyExchangeRaterSelector(Optional.empty());

    public static OptionalCurrencyExchangeRaterSelector with(final Optional<CurrencyExchangeRaterSelector> value) {
        Objects.requireNonNull(value, "value");

        return value.isPresent() ?
            new OptionalCurrencyExchangeRaterSelector(value) :
            EMPTY;
    }

    private OptionalCurrencyExchangeRaterSelector(final Optional<CurrencyExchangeRaterSelector> value) {
        this.value = value;
    }

    @Override
    public Optional<CurrencyExchangeRaterSelector> value() {
        return this.value;
    }

    private final Optional<CurrencyExchangeRaterSelector> value;

    // CanBeEmpty.......................................................................................................

    @Override
    public boolean isEmpty() {
        return this.value.isEmpty();
    }

    // Object...........................................................................................................

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }

    @Override
    public boolean equals(final Object other) {
        return this == other ||
            other instanceof OptionalCurrencyExchangeRaterSelector &&
                this.equals0(Cast.to(other));
    }

    private boolean equals0(final OptionalCurrencyExchangeRaterSelector other) {
        return this.value.equals(other.value);
    }

    @Override
    public String toString() {
        return this.value.map(Object::toString)
            .orElse("");
    }
}
