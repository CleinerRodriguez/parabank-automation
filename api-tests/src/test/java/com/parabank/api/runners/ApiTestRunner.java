package com.parabank.api.runners;

import com.intuit.karate.junit5.Karate;

public class ApiTestRunner {
    @Karate.Test
    Karate RunAll ()

    {
        return Karate.run("classpath:features").relativeTo(getClass());
    }
}