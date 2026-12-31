package no.nav.familie.ks.infotrygd.replika.converters

import no.nav.commons.foedselsnummer.Foedselsnummer
import no.nav.infotrygd.kontantstotte.model.converters.ReversedLongFoedselNrConverter
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class ReversedLongFoedselsnummerConverterTest {
    private val converter = ReversedLongFoedselNrConverter()

    @Test
    fun convertToDatabaseColumn() {
        assertThat(converter.convertToDatabaseColumn(null)).isEqualTo(0)
        assertThat(converter.convertToDatabaseColumn(Foedselsnummer("01415472168")))
            .isEqualTo(54410172168L)
    }

    @Test
    fun convertToEntityAttribute() {
        val full = 54410172168L
        val short = 410125953L

        println()

        assertThat(converter.convertToEntityAttribute(full))
            .isEqualTo(Foedselsnummer("01415472168"))
        assertThat(converter.convertToEntityAttribute(short))
            .isEqualTo(Foedselsnummer("01410025953"))
        assertThat(converter.convertToEntityAttribute(0)).isNull()
    }
}
