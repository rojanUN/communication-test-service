package com.swifttech.communication.service.specification;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.entity.MessageTemplateEntity;
import com.swifttech.communication.payload.request.MessageTemplateDataRequest;
import jakarta.persistence.criteria.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.domain.Specification;

public class MessageTemplateSpecification {

    private MessageTemplateSpecification() {

    }

    public static Specification<MessageTemplateEntity> messageTemplate(MessageTemplateDataRequest request) {
        return (root, query, criteriaBuilder) -> {

            Predicate finalPredicate = criteriaBuilder.conjunction(); // Initial empty predicate
            if (StringUtils.isNotBlank(request.getChannel())) {
                Predicate channelPredicate = criteriaBuilder.equal(criteriaBuilder.lower(root
                        .get("channel").as(String.class)), request.getChannel()
                        .toLowerCase());
                finalPredicate = criteriaBuilder.and(finalPredicate, channelPredicate);
            }

            if (StringUtils.isNotBlank(request.getSearchText())) {
                Predicate searchTextPredicate = criteriaBuilder.or(
                        criteriaBuilder.like(root.get("module").as(String.class), likePattern(request.getSearchText())),
                        criteriaBuilder.like(criteriaBuilder.lower(root
                                .get("title")), likePattern(request.getSearchText()
                                .toLowerCase())));
                finalPredicate = criteriaBuilder.and(finalPredicate, searchTextPredicate);
            }

            return finalPredicate;
        };
    }

    private static String likePattern(String value) {
        return "%" + value + "%";
    }
}
