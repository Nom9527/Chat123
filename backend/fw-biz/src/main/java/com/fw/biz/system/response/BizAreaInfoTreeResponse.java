package com.fw.biz.system.response;

import com.fw.biz.system.entity.BizAreaInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 地域信息
 * </p>
 *
 * @author Jiangshijian
 * @since 2024-02-02
 */
@Getter
@Setter
@Schema(name = "地域信息查询树形结果")
@AllArgsConstructor
@NoArgsConstructor
public class BizAreaInfoTreeResponse implements Serializable {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "类型 1国家，2省，3市，4区")
    private Integer type;

    @Schema(description = "子集")
    private List<BizAreaInfoTreeResponse> children;

    public static List<BizAreaInfoTreeResponse> convertToTree(List<BizAreaInfo> bizAreaInfos, Long parentId) {
        Map<Long, List<BizAreaInfo>> groupedByParentId = bizAreaInfos.stream()
                .collect(Collectors.groupingBy(BizAreaInfo::getParentId));
        return buildTree(groupedByParentId, parentId);
    }

    private static List<BizAreaInfoTreeResponse> buildTree(Map<Long, List<BizAreaInfo>> groupedByParentId, Long parentId) {
        List<BizAreaInfo> children = groupedByParentId.get(parentId);
        return children == null ? List.of() :
                children.stream()
                        .sorted(Comparator.comparingLong(BizAreaInfo::getId))
                        .map(child -> new BizAreaInfoTreeResponse(
                                child.getId(),
                                child.getName(),
                                child.getType(),
                                buildTree(groupedByParentId, child.getId())
                        ))
                        .collect(Collectors.toList());
    }
}
