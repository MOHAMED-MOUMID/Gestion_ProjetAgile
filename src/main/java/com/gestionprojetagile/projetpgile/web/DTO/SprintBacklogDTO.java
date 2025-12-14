package com.gestionprojetagile.projetpgile.web.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class SprintBacklogDTO {

    private Long id;
    private String name;
    private Date startDate;
    private Date endDate;


}
