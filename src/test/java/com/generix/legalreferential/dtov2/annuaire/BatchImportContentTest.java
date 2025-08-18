package com.generix.legalreferential.dtov2.annuaire;

import static org.assertj.core.api.Assertions.assertThat;

import com.generix.legalreferential.dtov2.enumeration.OperationEnum;
import com.generix.legalreferential.dtov2.request.CreateCodeRoutageBody;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BatchImportContentTest {

    private CreateCodeRoutageBody codeRoutageMock1;
    private CreateCodeRoutageBody codeRoutageMock2;
    private LigneAnnuaireEtendueBody ligneMock1;
    private LigneAnnuaireEtendueBody ligneMock2;

    @BeforeEach
    void setUp() {
        codeRoutageMock1 = new CreateCodeRoutageBody(); // You may populate fields if needed
        codeRoutageMock2 = new CreateCodeRoutageBody();
        ligneMock1 = new LigneAnnuaireEtendueBody();
        ligneMock2 = new LigneAnnuaireEtendueBody();
    }

    @Test
    void testNoArgsConstructor() {
        BatchImportContent content = new BatchImportContent();
        assertThat(content.getCodesRoutage()).isNull();
        assertThat(content.getLignesAdressage()).isNull();
    }

    @Test
    void testAllArgsConstructor() {
        List<CreateCodeRoutageBody> codes = List.of(codeRoutageMock1, codeRoutageMock2);
        List<LigneAnnuaireEtendueBody> lignes = List.of(ligneMock1, ligneMock2);

        BatchImportContent content = new BatchImportContent(codes, lignes);

        assertThat(content.getCodesRoutage()).containsExactly(codeRoutageMock1, codeRoutageMock2);
        assertThat(content.getLignesAdressage()).containsExactly(ligneMock1, ligneMock2);
    }

    @Test
    void testSettersAndGetters() {
        BatchImportContent content = new BatchImportContent();

        content.setCodesRoutage(List.of(codeRoutageMock1));
        content.setLignesAdressage(List.of(ligneMock1));

        assertThat(content.getCodesRoutage()).containsExactly(codeRoutageMock1);
        assertThat(content.getLignesAdressage()).containsExactly(ligneMock1);
    }

    @Test
    void testBuilderStyleMethods() {
        BatchImportContent content = new BatchImportContent()
            .codesRoutage(new ArrayList<>())
            .addCodesRoutageItem(codeRoutageMock1)
            .lignesAdressage(new ArrayList<>())
            .addLignesAdressageItem(ligneMock1);

        assertThat(content.getCodesRoutage()).containsExactly(codeRoutageMock1);
        assertThat(content.getLignesAdressage()).containsExactly(ligneMock1);
    }

    @Test
    void testAddCodesRoutageItemWhenNull() {
        BatchImportContent content = new BatchImportContent();
        content.addCodesRoutageItem(codeRoutageMock1);
        assertThat(content.getCodesRoutage()).containsExactly(codeRoutageMock1);
    }

    @Test
    void testAddLignesAdressageItemWhenNull() {
        BatchImportContent content = new BatchImportContent();
        content.addLignesAdressageItem(ligneMock1);
        assertThat(content.getLignesAdressage()).containsExactly(ligneMock1);
    }

    @Test
    void testEqualsAndHashCode() {
        List<CreateCodeRoutageBody> codes = List.of(codeRoutageMock1);
        List<LigneAnnuaireEtendueBody> lignes = List.of(ligneMock1);

        BatchImportContent content1 = new BatchImportContent(codes, lignes);
        BatchImportContent content2 = new BatchImportContent(codes, lignes);

        assertThat(content1).isEqualTo(content2);
        assertThat(content1.hashCode()).isEqualTo(content2.hashCode());
    }

    @Test
    void testNotEquals() {
        CreateCodeRoutageBody code1 = new CreateCodeRoutageBody();
        code1.setIdentifiantRoutage("R1");

        LigneAnnuaireEtendueBody ligne1 = new LigneAnnuaireEtendueBody();
        ligne1.setOperation(OperationEnum.CREATION);

        CreateCodeRoutageBody code2 = new CreateCodeRoutageBody();
        code2.setIdentifiantRoutage("R2");

        LigneAnnuaireEtendueBody ligne2 = new LigneAnnuaireEtendueBody();
        ligne2.setOperation(OperationEnum.MODIFICATION);

        BatchImportContent content1 = new BatchImportContent(List.of(code1), List.of(ligne1));
        BatchImportContent content2 = new BatchImportContent(List.of(code2), List.of(ligne2));

        assertThat(content1).isNotEqualTo(content2);
    }

    @Test
    void testToStringContainsFields() {
        BatchImportContent content = new BatchImportContent();
        content.addCodesRoutageItem(codeRoutageMock1);
        content.addLignesAdressageItem(ligneMock1);

        String toString = content.toString();

        assertThat(toString).contains("codesRoutage").contains("lignesAdressage");
    }
}
