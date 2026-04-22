
package ca.sheridancollege.sania.database;

import ca.sheridancollege.sania.beans.Mission;
import org.springframework.stereotype.Repository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import java.util.List;

@Repository
public class DatabaseAccess {

    private NamedParameterJdbcTemplate jdbc;

    public DatabaseAccess(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Mission> getMissionsByAgent(String agent) {
        String sql = "SELECT * FROM mission WHERE agent = :agent";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("agent", agent);
        return jdbc.query(sql, params, new BeanPropertyRowMapper<>(Mission.class));
    }

    public Mission getMissionById(Long id) {
        String sql = "SELECT * FROM mission WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", id);

        try {
            return jdbc.queryForObject(sql, params, new BeanPropertyRowMapper<>(Mission.class));
        } catch (EmptyResultDataAccessException e) {
            System.out.println("No mission found for ID = " + id);
            return null;
        }
    }

    public void insertMission(Mission mission) {
        String sql = "INSERT INTO mission (agent, title, gadget1, gadget2) " +
                     "VALUES (:agent, :title, :gadget1, :gadget2)";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("agent", mission.getAgent());
        params.addValue("title", mission.getTitle());
        params.addValue("gadget1", mission.getGadget1());
        params.addValue("gadget2", mission.getGadget2());
        jdbc.update(sql, params);
    }

    public int updateMission(Mission mission) {
        String sql = "UPDATE mission SET title = :title, "
        		+ "gadget1 = :gadget1, gadget2 = :gadget2"
        		+ " WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("title", mission.getTitle());
        params.addValue("gadget1", mission.getGadget1());
        params.addValue("gadget2", mission.getGadget2());
        params.addValue("id", mission.getId());
        return jdbc.update(sql, params);
    }

    public void deleteMissionById(Long id) {
        String sql = "DELETE FROM mission WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", id);
        jdbc.update(sql, params);
    }
}
