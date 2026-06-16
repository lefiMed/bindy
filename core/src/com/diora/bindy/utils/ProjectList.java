package com.diora.bindy.utils;

import com.badlogic.gdx.utils.Array;
import com.diora.bindy.view.fragment.ShowMsg;

public class ProjectList {

   public Array<String> projects = new Array<>();
   public int selected;


   public boolean add(String newProjectName){
      if(!projects.contains(newProjectName, false)){
         projects.add(newProjectName);
         ShowMsg.msg("project :"+newProjectName+" add successfully");
         selected = projects.size-1;
         return true;
      }else {
         ShowMsg.error("project :"+newProjectName+" already exist");
         return false;
      }
   }

   public boolean remove(String projectName){
      if(projects.contains(projectName, false)) {
         int oldIndex = projects.indexOf(projectName, false);
         while (projects.removeValue(projectName, false)) {
            ShowMsg.msg("project :" + projectName + " removed successfully");
         }
         selected = oldIndex-1;
         if(selected == -1 && projects.size>0){
             selected = 0;
         }
         return true;
      }
      else {
         ShowMsg.error("project :" + projectName + " not found");
         return false;
      }
   }


}
