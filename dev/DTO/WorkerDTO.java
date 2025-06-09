package DTO;

import java.util.Date;

public record WorkerDTO( String id,
                         String name,
                         String bankName,
                         String bankBranch,
                         String bankNumber,
                         double salary,
                         String termsOfEmployment,
                         Date dealStartDate,
                         boolean isFire,
                         String password,
                         String BranchName) {
}
