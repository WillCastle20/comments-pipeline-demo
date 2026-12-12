package edu.shadsluiter.comments.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import java.util.ArrayList;

import edu.shadsluiter.comments.data.CommentsDAO;
import edu.shadsluiter.comments.model.AppComment;

@Controller
public class MainController {

    private final CommentsDAO commentsDAO = new CommentsDAO();

    @GetMapping("/")
    public String index(Model model,
            @RequestParam(name = "author", required = false) String author) {

        List<AppComment> allComments = commentsDAO.getComments();
        List<AppComment> filteredComments = new ArrayList<>();

        for (AppComment comment : allComments) {
            if (author == null || author.isBlank() ||
                comment.getAuthor().equalsIgnoreCase(author.trim())) {
                filteredComments.add(comment);
            }
        }

        model.addAttribute("comments", filteredComments);
        model.addAttribute("displayedCount", filteredComments.size());
        model.addAttribute("totalCount", allComments.size());
        model.addAttribute("author", author);

        return "index";
    }

    @PostMapping("/submitComment")
    public String submitComment(String author, String content) {
        commentsDAO.addComment(author, content);

        return "redirect:/";
    }
}