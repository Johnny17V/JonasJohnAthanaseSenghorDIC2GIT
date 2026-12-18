package sn.ept.edu;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class FilmCategoryId implements Serializable {
    @Serial
    private static final long serialVersionUID = 8317897282786604145L;
    @Column(name = "film_id", columnDefinition = "smallint UNSIGNED not null")
    private Integer filmId;

    @Column(name = "category_id", columnDefinition = "tinyint UNSIGNED not null")
    private Short categoryId;


}