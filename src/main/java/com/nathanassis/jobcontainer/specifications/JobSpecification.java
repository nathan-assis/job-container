package com.nathanassis.jobcontainer.specifications;

import com.nathanassis.jobcontainer.models.Job;
import com.nathanassis.jobcontainer.models.enums.LevelEnum;
import com.nathanassis.jobcontainer.models.enums.SourceEnum;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.List;

public class JobSpecification {
    public static Specification<Job> hasLevels(List<Integer> levels) {
        return (root, query, builder) -> {
            if (levels == null || levels.isEmpty()) {
                return builder.conjunction();
            }
            return root.get("level").in(
                    levels.stream().map(i -> LevelEnum.values()[i]).toList()
            );
        };
    }

    public static Specification<Job> hasSources(List<Integer> sources) {
        return (root, query, builder) -> {
            if (sources == null || sources.isEmpty()) {
                return builder.conjunction();
            }
            return root.get("source").in(
                    sources.stream().map(i -> SourceEnum.values()[i]).toList()
            );
        };
    }

    public static Specification<Job> createdWithinLastMinutes(Integer minutes) {
        return (root, query, builder) -> {
            if (minutes == null || minutes < 0) {
                return builder.conjunction();
            }
            LocalDateTime timeLimit = LocalDateTime.now().minusMinutes(minutes);
            return builder.greaterThan(root.get("createdAt"), timeLimit);
        };
    }

}
