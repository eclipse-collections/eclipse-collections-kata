/*
 * Copyright (c) 2022 Goldman Sachs and others.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * and Eclipse Distribution License v. 1.0 which accompany this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v10.html
 * and the Eclipse Distribution License is available at
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */

package org.eclipse.collections.companykata;

import org.eclipse.collections.api.block.function.Function;
import org.eclipse.collections.api.block.predicate.Predicate;
import org.eclipse.collections.api.list.MutableList;
import org.eclipse.collections.impl.factory.Lists;
import org.eclipse.collections.impl.test.Verify;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Below are links to APIs that may be helpful during these exercises.
 *
 * <p/>
 * {@link MutableList#collect(Function)}<br>
 * {@link MutableList#select(Predicate)}<br>
 *
 * @see <a href="http://eclipse.github.io/eclipse-collections-kata/company-kata/#/1">Exercise 1 Slides</a>
 */
public class Exercise1Test extends CompanyDomainForKata
{
    /**
     * Get the name of each of the company's customers.
     */
    @Test
    @Tag("SOLUTION")
    public void getCustomerNames()
    {
        Function<Customer, String> nameFunction = Customer::getName;
        MutableList<String> customerNames = this.company.getCustomers().collect(nameFunction);

        var expectedNames = Lists.mutable.with("Fred", "Mary", "Bill");
        Assertions.assertEquals(expectedNames, customerNames);
    }

    /**
     * Get the city for each of the company's customers.
     */
    @Test
    @Tag("SOLUTION")
    public void getCustomerCities()
    {
        MutableList<String> customerCities = this.company.getCustomers().collect(Customer::getCity);

        var expectedCities = Lists.mutable.with("London", "Liphook", "London");
        Assertions.assertEquals(expectedCities, customerCities);
    }

    /**
     * Get the names of the customers who come from London.
     */
    @Test
    @Tag("SOLUTION")
    public void getLondonCustomers()
    {
        MutableList<String> customerNamesFromLondon = this.company.getCustomers().collectIf(
                customer -> "London".equals(customer.getCity()), Customer::getName);

        var expectedNames = Lists.mutable.with("Fred", "Bill");
        Assertions.assertEquals(expectedNames, customerNamesFromLondon);
    }
}
