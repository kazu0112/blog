package com.example.blog;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ArticleTest {

    // テスト用のArticleを作る補助メソッド
    private Article articleWithBody(String body) {
        Article article = new Article();
        article.setBody(body);
        return article;
    }

    @Test
    public void shortBodyIsReturnedAsIs() {
        Article article = articleWithBody("短い本文です。");
        assertEquals("短い本文です。", article.getExcerpt());
    }

    @Test
    public void longBodyIsCutTo60CharsWithEllipsis() {
        Article article = articleWithBody("あ".repeat(61));
        assertEquals("あ".repeat(60) + "……", article.getExcerpt());
    }

    @Test
    public void bodyWithExactly60CharsIsReturnedAsIs() {
        Article article = articleWithBody("あ".repeat(60));
        assertEquals("あ".repeat(60), article.getExcerpt());
    }

    @Test
    public void nullBodyReturnsEmptyString() {
        Article article = articleWithBody(null);
        assertEquals("", article.getExcerpt());
    }
}