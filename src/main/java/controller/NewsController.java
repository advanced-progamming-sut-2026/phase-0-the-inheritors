package controller;

import model.AppState;
import model.NewsItem;
import model.User;
import service.UserService;
import view.ConsoleView;

import java.util.List;

/**
 * کنترلر منوی اخبار.
 * نمایش اخبار خوانده‌نشده و تمام اخبار کاربر.
 */
public class NewsController {

    private final UserService userService;
    private final AppState appState;
    private final ConsoleView view;

    public NewsController(UserService userService, AppState appState, ConsoleView view) {
        this.userService = userService;
        this.appState = appState;
        this.view = view;
    }

    /** دستور "menu news show-unread" - اخبار خوانده‌نشده را نمایش می‌دهد و mark می‌کند */
    public void showUnread() {
        User currentUser = appState.getCurrentUser();
        String unreadMessage = userService.getAndMarkUnreadNews(currentUser);

        if (unreadMessage == null){
            view.printInfo("No unread news");
            return;
        }
        view.printInfo(unreadMessage);
    }

    /** دستور "menu news show-all" - تمام اخبار کاربر را نمایش می‌دهد */
    public void showAll() {
        User currentUser = appState.getCurrentUser();
        List<NewsItem> news = currentUser.getNews();

        if (news.isEmpty() || news == null){
            view.printInfo("No news available");
            return;
        }

    }
}
