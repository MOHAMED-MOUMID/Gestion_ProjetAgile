package com.gestionprojetagile.projetpgile.web.service.interfaceservice;

import com.gestionprojetagile.projetpgile.web.Enities.UserStory;

import java.util.Collection;
import java.util.List;

public interface IUserStory {

    UserStory createUserStory(UserStory userStory);

    UserStory getUserStoryById(Long id);

    UserStory updateUserStory(Long id, UserStory userStory);

    List<UserStory> getAllUserStories();

    void deleteUserStory(Long id);

    UserStory updateUserStoryStatus(Long userStoryId, String status);

    Collection<UserStory> getUserStoriesByProductBacklogId(Long productBacklogId);

    Collection<UserStory> getUserStoriesByEpicId(Long epicId);

    void prioritizeUserStoriesProdBl(long id);

    void prioritizeUserStoriesSprintBl(long id);

}
