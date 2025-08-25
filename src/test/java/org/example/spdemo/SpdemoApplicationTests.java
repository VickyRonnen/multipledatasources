package org.example.spdemo;

import org.example.spdemo.primary.PersonRepository1;
import org.example.spdemo.secondary.PersonRepository2;
import org.example.spdemo.ternary.PersonRepository3;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpdemoApplicationTests {
    @Autowired
    private PersonRepository1 personRepository1;
    @Autowired
    private PersonRepository2 personRepository2;
    @Autowired
    private PersonRepository3 personRepository3;

    @Test
    void contextLoads() {
        Assertions.assertNotNull(personRepository1);
        Assertions.assertNotNull(personRepository2);
        Assertions.assertNotNull(personRepository3);

        Assertions.assertEquals(3, personRepository1.getPersonCount());
        Assertions.assertEquals(3, personRepository2.getPersonCount());
        Assertions.assertEquals(1, personRepository3.getPersonCount());
    }

}
