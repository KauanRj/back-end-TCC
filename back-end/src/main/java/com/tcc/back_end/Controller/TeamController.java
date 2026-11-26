
package com.tcc.back_end.Controller;

import com.tcc.back_end.DTO.TeamResponseDTO;
import com.tcc.back_end.Model.Team;
import com.tcc.back_end.Service.TeamService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/edu")
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @PostMapping("/cadteam")
    public String cadastrarTeam(@RequestBody Team team) {
        return teamService.cadastrarTeam(team);
    }

    @GetMapping("/listteam")
    public List<TeamResponseDTO> listarTeam() {

        List<TeamResponseDTO> listaDTO = new ArrayList<>();

        for (Team team : teamService.getListaTeam()) {
            listaDTO.add(new TeamResponseDTO(team));
        }

        return listaDTO;
    }

    @GetMapping("/team/{id}")
    public ResponseEntity<TeamResponseDTO> buscarTeamPorId(@PathVariable Integer id) {

        Team team = teamService.buscarTeamPorId(id);

        if (team == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new TeamResponseDTO(team));
    }

    @PutMapping("/upteam/{id}")
    public String atualizarTeam(@PathVariable Integer id, @RequestBody Team team) {
        return teamService.updateTeam(id, team);
    }

    @PutMapping("/acesso/{id}/{ativo}")
    public String alterarAcesso(@PathVariable Integer id, @PathVariable boolean ativo) {
        return teamService.alterarAcesso(id, ativo);
    }

    @DeleteMapping("/delteam/{id}")
    public String deletarTeam(@PathVariable Integer id) {
        return teamService.deleteTeam(id);
    }
}
