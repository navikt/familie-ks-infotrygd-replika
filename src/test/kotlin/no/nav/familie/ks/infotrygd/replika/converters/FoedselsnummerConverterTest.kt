package no.nav.familie.ks.infotrygd.replika.converters

import no.nav.commons.foedselsnummer.Foedselsnummer
import no.nav.familie.ks.infotrygd.replika.model.converters.FoedselNrConverter
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class FoedselsnummerConverterTest {
    private val converter = FoedselNrConverter()

    private val str = "01415472168"
    private val fnr = Foedselsnummer(str)

    @Test
    fun convertToDatabaseColumn() {
        assertThat(converter.convertToDatabaseColumn(fnr)).isEqualTo(str)
        assertThat(converter.convertToDatabaseColumn(null)).isNull()
    }

    @Test
    fun convertToEntityAttribute() {
        assertThat(converter.convertToEntityAttribute(str)).isEqualTo(fnr)
        assertThat(converter.convertToEntityAttribute(null)).isNull()
    }
}
