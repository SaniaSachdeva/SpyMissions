package ca.sheridancollege.sania.controller;

import ca.sheridancollege.sania.beans.Mission;
import ca.sheridancollege.sania.database.DatabaseAccess;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private DatabaseAccess dao;

    // ---------- INDEX ----------
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("agents", new Mission().getAgents());
        return "index";
    }

    // ---------- VIEW MISSIONS ----------
    @GetMapping("/viewMissions")
    public String viewMissions(@RequestParam String agent, Model model, HttpSession session) {
        session.setAttribute("selectedAgent", agent);
        model.addAttribute("agent", agent);
        model.addAttribute("missions", dao.getMissionsByAgent(agent));
        return "view_mission";
    }

    // ---------- CREATE MISSION FORM ----------
    @GetMapping("/createMission")
    public String createMissionForm(@RequestParam String agent, Model model, HttpSession session) {
        session.setAttribute("selectedAgent", agent);
        Mission m = new Mission();
        m.setAgent(agent);
        model.addAttribute("mission", m);
        return "create_mission";
    }

    // ---------- CREATE MISSION SUBMIT ----------
    @PostMapping("/createMission")
    public String createMission(@ModelAttribute Mission mission, HttpSession session, Model model) {
        dao.insertMission(mission);
        String agent = (String) session.getAttribute("selectedAgent");
        model.addAttribute("agent", agent);
        model.addAttribute("missions", dao.getMissionsByAgent(agent));
        return "view_mission";
    }

    // ---------- EDIT MISSION ----------
    @GetMapping("/editMission/{id}")
    public String editMission(@PathVariable Long id, Model model) {
        model.addAttribute("mission", dao.getMissionById(id));
        return "edit_mission";
    }

    // ---------- UPDATE MISSION ----------
    @PostMapping("/updateMission")
    public String updateMission(@ModelAttribute Mission mission, HttpSession session, Model model) {
        dao.updateMission(mission);
        String agent = (String) session.getAttribute("selectedAgent");
        model.addAttribute("agent", agent);
        model.addAttribute("missions", dao.getMissionsByAgent(agent));
        return "view_mission";
    }

    // ---------- DELETE MISSION ----------
    @GetMapping("/deleteMission/{id}")
    public String deleteMission(@PathVariable Long id, HttpSession session, Model model) {
        dao.deleteMissionById(id);
        String agent = (String) session.getAttribute("selectedAgent");
        model.addAttribute("agent", agent);
        model.addAttribute("missions", dao.getMissionsByAgent(agent));
        return "view_mission";
    }
}

