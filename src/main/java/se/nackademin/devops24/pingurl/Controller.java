package se.nackademin.devops24.pingurl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import se.nackademin.devops24.pingurl.model.PingedURL;

import java.util.Collection;

@org.springframework.stereotype.Controller
public class Controller {

    private static final Logger logger = LoggerFactory.getLogger(Controller.class);
    private final PingUrlService pingUrlService;

    public Controller(PingUrlService pingUrlService) {
        this.pingUrlService = pingUrlService;
    }

    @GetMapping("/")
    public ModelAndView index() {
        var modelAndView = new ModelAndView("index");
        logger.info("Handling request to /");

        Collection<PingedURL> urls = pingUrlService.getPingUrls();

        modelAndView.addObject("urls", urls);
        return modelAndView;
    }

    @PostMapping("/pingurl")
    public RedirectView addUrl(@RequestParam String url, @RequestParam String name) {
        try {
        logger.info("Received new URL: {} with name: {}", url, name);
        pingUrlService.addPingUrl(url, name);
        return new RedirectView("/");
    } catch (IllegalArgumentException e) {
        logger.error("Error adding URL: {}", e.getMessage());
        return new RedirectView("/?error=" + e.getMessage());
    }
    
    }
    @PostMapping("/deleteurl")
    public RedirectView deleteUrl(@RequestParam("name")String name) {
        try {
        logger.info("Received request to delete URL with name: {}", name);
        pingUrlService.deleteUrlFromPing(name);
        return new RedirectView("/");
        } catch (IllegalArgumentException e) {
        logger.error("Error deleting URL: {}", e.getMessage());
        return new RedirectView("/?error=" + e.getMessage());
    }

    }
      @PostMapping("/pingnow")
    public RedirectView pingNow(@RequestParam("name")String name) {
        try {
        logger.info("Pinging now: {}", name);
        pingUrlService.pingNow(name); //anropar metoden vi skapade i PingUrlService
        return new RedirectView("/");
        } catch (IllegalArgumentException e) {
        logger.error("Error pinging URL: {}", e.getMessage());
        return new RedirectView("/?error=" + e.getMessage());  
    }



}}