package com.gestionprojetagile.projetpgile.web.service.interfaceservice;


import com.gestionprojetagile.projetpgile.web.Enities.SprintBacklog;
import com.gestionprojetagile.projetpgile.web.Enities.Task;
import com.gestionprojetagile.projetpgile.web.Enities.UserStory;

public interface ISprintBacklog {
    SprintBacklog createSprintBacklog(SprintBacklog sprintBacklog);
    SprintBacklog getSprintBacklogById(Long id);
    SprintBacklog updateSprintBacklog(Long id, SprintBacklog sprintBacklog);
    void deleteSprintBacklog(Long id);
    void addUserStoriesToSprintBl(Long id, UserStory userstory);
    void removeUserStoryFromSprintBacklog(Long sprintBacklogId, Long userStoryId);
    Task addTaskToUserStoryInSprintBacklog(Long userStoryId, Task task);
    void deleteTasksFromUserStory(Long sprintBacklogId, Long taskId);
}
