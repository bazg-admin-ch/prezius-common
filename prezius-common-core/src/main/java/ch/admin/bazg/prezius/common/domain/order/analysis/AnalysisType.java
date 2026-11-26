package ch.admin.bazg.prezius.common.domain.order.analysis;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Set;

@RequiredArgsConstructor
@Getter
public enum AnalysisType {
    CONFORMITY_EVALUATION(AnalysisOrderType.ANALYSIS, false), // Konformitätsbewertung
    DETERMINATION_ON_SAMPLES(AnalysisOrderType.ANALYSIS, false), // Bestimmung auf Muster
    DETERMINATION_ON_MELTING_POINT(AnalysisOrderType.ANALYSIS, false), // Bestimmung auf Schmelzpunkt
    CONFORMITY_EVALUATION_COATING(AnalysisOrderType.ANALYSIS, false), // Konformitätsbewertung Überzug
    SAMPLES_FROM_HALLMARKING(AnalysisOrderType.ANALYSIS, true), // Kontrollproben aus der amtlichen Punzierung
    SAMPLES_FROM_OTHER_PROCESSES(AnalysisOrderType.ANALYSIS, true),  // Importkontrolle / Marktüberwachung

    EXPERTISE_ON_FINISHED_GOODS(AnalysisOrderType.EXPERTISE, false), // Expertisen von fertigen Waren
    DETERMINATION_COMPOSITION_WITH_LAYERS(AnalysisOrderType.EXPERTISE, false) // Bestimmung von Zusammensetzung im Zusammenhang mit der Verwendung von Schichten
    ;

    private final AnalysisOrderType type;
    private final boolean internal;

    public boolean hasOptions() {
        return Set.of(DETERMINATION_ON_SAMPLES, DETERMINATION_ON_MELTING_POINT).contains(this);
    }
}
