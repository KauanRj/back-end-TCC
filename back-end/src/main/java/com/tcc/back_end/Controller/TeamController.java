package com.tcc.back_end.Controller;

import com.tcc.back_end.DTO.TeamResponseDTO;
import com.tcc.back_end.Model.Team;
import com.tcc.back_end.Service.TeamService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/edu")
public class TeamController {

    private TeamService teamService;

    public TeamController(TeamService teamService){
        this.teamService = teamService;
    }

    @PostMapping("/cadteam")
    public String CadastrarTeam(@RequestBody Team team){
        return teamService.cadastrarTeam(team);
    }

    @GetMapping("/listteam")
    public List<TeamResponseDTO> ListarTeam() {

        List<TeamResponseDTO> listaDTO = new ArrayList<>();

        for (Team team : teamService.getListaTeam()) {
            listaDTO.add(new TeamResponseDTO(team));
        }

        return listaDTO;
    }

    @GetMapping("/team/{id}")
    public TeamResponseDTO BuscarTeamPorId(@PathVariable Integer id) {

        Team team = teamService.buscarTeamPorId(id);

        if (team == null) {
            return null;
        }

        return new TeamResponseDTO(team);
    }

    @PutMapping("/upteam/{id}")
    public String AtualizarTeam(@PathVariable Integer id, @RequestBody Team team){
        return teamService.updateTeam(id, team);
    }

    @PutMapping("/acesso/{id}/{ativo}")
    public String AlterarAcesso(@PathVariable Integer id, @PathVariable boolean ativo){
        return teamService.alterarAcesso(id, ativo);
    }

    @DeleteMapping("/delteam/{id}")
    public String DeletarTeam(@PathVariable Integer id){
        return teamService.deleteTeam(id);
    }
}