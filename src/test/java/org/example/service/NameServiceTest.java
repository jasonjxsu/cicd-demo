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
    public void testGetName() {
        assert "jason".equals(nameService.getName(0));
    }

    @Test
    public void testGetLastName() {
        assert "daisy".equals(nameService.getLastName());
    }

    @Test
    public void testGetManName() {
        assert "jason".equals(nameService.getManName()) ||
                "syson".equals(nameService.getManName());
    }
}
