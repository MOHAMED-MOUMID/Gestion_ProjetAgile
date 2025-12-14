package com.gestionprojetagile.projetpgile.web.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserStoryDTO {
    private Long id;
    private String title;
    private String entanque;
    private String jesouhaite;
    private String afinde;
    private String priority;
    private String status;


}
