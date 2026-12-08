package org.example.adminmodule.presentation.model;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class AdminPageInfo {

    private final Map<String, PageMetadata> pages = Map.of(
            "dashboard", new PageMetadata(
                    "Главная / Обзор",
                    "Панель управления"
            ),
            "devices", new PageMetadata(
                    "Главная / Девайсы",
                    "Девайсы"
            ),
            "users", new PageMetadata(
                    "Главная / Пользователи",
                    "Пользователи"
            ),
            "receivers", new PageMetadata(
                    "Главная / Приёмники",
                    "Приёмники"
            ),
            "transmitters", new PageMetadata(
                    "Главная / Ретрансляторы",
                    "Ретрансляторы"
            ),
            "settings", new PageMetadata(
                    "Главная / Настройки",
                    "Настройки"
            )
    );

    public PageMetadata getPageMetadata(String pageKey) {
        PageMetadata metadata = pages.get(pageKey);

        if (metadata == null) {
            throw new IllegalArgumentException(
                    "Неизвестный раздел админки: " + pageKey
            );
        }

        return metadata;
    }

    public record PageMetadata(
            String pagePath,
            String pageTitle
    ) {}
}
