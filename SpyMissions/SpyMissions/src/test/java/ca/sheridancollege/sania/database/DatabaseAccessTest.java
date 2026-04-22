package ca.sheridancollege.sania.database;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import ca.sheridancollege.sania.beans.Mission;

@SpringBootTest
@AutoConfigureTestDatabase
public class DatabaseAccessTest {

    @Autowired
    private DatabaseAccess dao;

    @Test
    public void testInsertMission() {
        Mission m = new Mission();
        m.setAgent("Johnny English");
        m.setTitle("JUnit Mission");
        m.setGadget1("Pen");
        m.setGadget2("Car");

        int orgSize = dao.getMissionsByAgent("Johnny English").size();
        dao.insertMission(m);
        int newSize = dao.getMissionsByAgent("Johnny English").size();

        assertEquals(orgSize + 1, newSize);
    }

    @Test
    public void testDeleteMission() {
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

        int idInt = missions.get(0).getId();
        Long id = Long.valueOf(idInt);

        int orgSize = dao.getMissionsByAgent("Johnny English").size();
        dao.deleteMissionById(id);
        int newSize = dao.getMissionsByAgent("Johnny English").size();

        assertEquals(orgSize - 1, newSize);
    }
}


