package org.example.service;

import org.junit.Before;
import org.junit.Test;

public class NameServiceTest {

    private NameService nameService;

    @Before
    public void init() {
        nameService = new NameService();
    }

    @Test
    public void testGetFirstName() {
        assert "jason".equals(nameService.getName(0));
    }

//    @Test
//    public void testGetLastName() {
//        assert "jason".equals(nameService.getName(4));
//    }
}
