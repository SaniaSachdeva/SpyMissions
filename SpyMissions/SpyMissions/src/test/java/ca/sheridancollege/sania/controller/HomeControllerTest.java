package ca.sheridancollege.sania.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.util.LinkedMultiValueMap;

import ca.sheridancollege.sania.beans.Mission;
import ca.sheridancollege.sania.database.DatabaseAccess;

@SpringBootTest
@AutoConfigureTestDatabase
@AutoConfigureMockMvc
public class HomeControllerTest {

    @Autowired
    private DatabaseAccess dao;

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testIndex() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andDo(print());
    }

    @Test
    public void testCreateMission() throws Exception {
        LinkedMultiValueMap<String, String> requestParam = new LinkedMultiValueMap<>();
        requestParam.add("title", "JUnit Mission");
        requestParam.add("gadget1", "Pen");
        requestParam.add("gadget2", "Car");
        requestParam.add("agent", "Johnny English");

        int orgSize = dao.getMissionsByAgent("Johnny English").size();
        System.out.println("Before createMission: size=" + orgSize);

        mockMvc.perform(post("/createMission").params(requestParam))
                .andExpect(status().isOk())
                .andExpect(view().name("view_mission"))
                .andDo(print());

        int newSize = dao.getMissionsByAgent("Johnny English").size();
        System.out.println("After createMission: size=" + newSize);

        assertEquals(orgSize + 1, newSize);
    }

    @Test
    public void testUpdateMission() throws Exception {
        List<Mission> missions = dao.getMissionsByAgent("Johnny English");
        if (missions.isEmpty()) {
            Mission m = new Mission();
            m.setAgent("Johnny English");
            m.setTitle("Temp Mission");
            m.setGadget1("Watch");
            m.setGadget2("Car");
            dao.insertMission(m);
            missions = dao.getMissionsByAgent("Johnny English");
        }

        Mission mission = missions.get(0);
        mission.setTitle("Updated Mission");

        mockMvc.perform(post("/updateMission").flashAttr("mission", mission))
                .andExpect(status().isOk())
                .andExpect(view().name("view_mission"))
                .andDo(print());

        assertEquals("Updated Mission", mission.getTitle());
    }

    @Test
    public void testDeleteMission() throws Exception {
        List<Mission> missions = dao.getMissionsByAgent("Johnny English");
        if (missions.isEmpty()) {
            Mission m = new Mission();
            m.setAgent("Johnny English");
            m.setTitle("Delete Test");
            m.setGadget1("Pen");
            m.setGadget2("Car");
            dao.insertMission(m);
            missions = dao.getMissionsByAgent("Johnny English");
        }

        int id = missions.get(0).getId();
        int orgSize = dao.getMissionsByAgent("Johnny English").size();
        System.out.println("Before delete: size=" + orgSize);

        mockMvc.perform(get("/deleteMission/{id}", id))
                .andExpect(status().isOk())
                .andExpect(view().name("view_mission"))
                .andDo(print());

        int newSize = dao.getMissionsByAgent("Johnny English").size();
        System.out.println("After delete: size=" + newSize);

        assertEquals(orgSize - 1, newSize);
    }
}
