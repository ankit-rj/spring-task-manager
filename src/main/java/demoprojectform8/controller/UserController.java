package demoprojectform8.controller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import demoprojectform8.binding.LoginUser;
import demoprojectform8.binding.Task;
import demoprojectform8.binding.User;
import demoprojectform8.entity.TaskEntity;
import demoprojectform8.entity.UserEntity;
import demoprojectform8.repository.TaskDao;
import demoprojectform8.repository.UserDao;
import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

	@Autowired
	private UserDao dao;
	
	@Autowired
	private TaskDao taskDao;
	
	
	@GetMapping("/showform")
	public String showregisterform(Model model) {
		model.addAttribute("user", new User());
		return "register";
	}
	
	@PostMapping("/saveuser")
	public String registeruser(User user, Model model) {
		UserEntity entity = new UserEntity();
		BeanUtils.copyProperties(user, entity);
		UserEntity save = dao.save(entity);

		if (save != null) {
			System.out.println("data saved!!! redirecting to login page...");
			// 🔹 Changed: redirect to /login instead of just returning the view
			return "redirect:/login";  
		} else {
			model.addAttribute("msg", "Registration Failed. Try Again!");
			return "register";
		}
	}

	// 🔹 Added: GET mapping to show login page
	@GetMapping("/login")
	public String showLoginForm(Model model) {
		model.addAttribute("user", new LoginUser());
		return "login";
	}

	@PostMapping("/login")
	public String login(LoginUser user, Model model, HttpSession session) {
		String username = user.getUsername();
		String pswd = user.getPassword();
		
		if ("Ankit".equals(username) && "Ankit@123".equals(pswd)) {
			session.setAttribute("user", username);
			session.setAttribute("pswd", pswd);
			return "home";
		} else {
			model.addAttribute("user", new LoginUser());
			model.addAttribute("msg", "LOGIN FAILED!");
			return "login";
		}
	}
	
	@GetMapping("/tasks/new")
	public String showt(Model model) {
		System.out.println("hiii");
		model.addAttribute("task", new Task());
		return "task";
	}
		
	@PostMapping("/tasks")
	public String savetask(Model model, Task task, HttpSession session) {
		System.out.println("hiii");
		String username = (String) session.getAttribute("user");
		System.out.println(username);
		UserEntity userentity = dao.findByName(username);

		TaskEntity entity = new TaskEntity();
		entity.setUserEntity(userentity);
		BeanUtils.copyProperties(task, entity);
		TaskEntity save = taskDao.save(entity);

		if (save != null) {
			model.addAttribute("msg", "Task saved successfully!");
			return "home";
		} else {
			return "task";
		}
	}
		
	@GetMapping("/tasks")
	public String viewtasks(HttpSession session, Model model) {
		String username = (String) session.getAttribute("user");
		UserEntity entity = dao.findByName(username);
		List<TaskEntity> tasks = taskDao.findByUserEntity(entity);
		model.addAttribute("tasks", tasks);
		return "viewtask";
	}
		
	@GetMapping("/signout")
	public String logout(HttpSession session, Model model) {
		session.invalidate();
		model.addAttribute("msg", "Logout successful!");
		model.addAttribute("user", new LoginUser());
		return "login";
	}	
}
