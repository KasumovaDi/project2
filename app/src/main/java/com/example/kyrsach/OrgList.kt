package com.example.kyrsach

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.SearchView
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.ArrayAdapter
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.Toast

class OrgList : AppCompatActivity() {

    lateinit var orgAdapter: orgAdapter
    private val dbHelper = DbHelper(this, null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_org)

        val orgList: RecyclerView = findViewById(R.id.org_list)
        val searchView: SearchView = findViewById(R.id.searchView)
        val categorySpinner: Spinner = findViewById(R.id.category_spinner)
        val nazad: ImageView = findViewById(R.id.image_nazad)

        val categories = listOf("All", "Children", "Medical", "Animal", "Families")
        val categoryAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = categoryAdapter

        nazad.setOnClickListener {
            val intent = Intent(this, Glavnia::class.java)
            startActivity(intent)
        }
        val org = arrayListOf<Organization>()
        org.add(
            Organization(
                1,
                "Благотворительный фонд «Give life»",
                "Мы хотим, чтобы в России любой ребенок или взрослый до 25 лет с онкологическим или гематологическим заболеванием мог получить самую эффективную и современную медицинскую помощь, а также немедицинскую поддержку. Все программы фонда направлены прежде всего на защиту интересов ребенка и его права на получение своевременной помощи. Программы финансируются только за счет частных пожертвований и помощи бизнеса, не за счет государственных грантов и субсидий.",
                "podari_life",
                "Подробнее тут: https://give-life.org",
                "Children",  false, "40703978300712001083", "JOINT STOCK COMPANY «OTP BANK»", "OTPVRUMMXXX"
            )
        )
        org.add(
            Organization(
                2,
                "Благотворительная организация «An ordinary miracle»",
                "Мы помогаем детям, которые борются с тяжелыми заболеваниями, проводим кампании по сбору средств и поддерживаем нуждающихся.",
                "chydo_org",
                "Подробнее тут: https://ordinarymiracle.org",
                "Children", false, "40703810064000001945", "ПАО «Сбербанк России»", "SABRRUMM"
            )
        )
        org.add(
            Organization(
                3,
                "Благотворительный фонд «Anna - Maria»",
                "Наша цель — помочь детям, страдающим от редких болезней, обеспечиваем медицинское обслуживание и проводим благотворительные мероприятия.",
                "anna_maria_org",
                "Подробнее тут: https://annamariafund.org",
                "Children", false, "40703840803000000148", "AO «RAIFFEISENBANK»", "RZBMRUMM"
            )
        )
        org.add(
            Organization(
                4,
                "Благотворительный Фонд «We are simple people»",
                "Мы помогаем детям с онкологическими заболеваниями и обеспечиваем их нужды. Проводим благотворительные акции и поддерживаем проекты на местах.",
                "people",
                "Подробнее тут: https://simplepeoplefund.org",
                "Families", false, "40703810756010000008", "ПАО «Сбербанк России»", "SABRRUMM"
            )
        )
        org.add(
            Organization(
                5,
                "Благотворительная организация «Together»",
                "Мы работаем с семьями, оказавшимися в трудной ситуации. Проводим мероприятия по сбору средств и поддерживаем подопечных в разных регионах.",
                "vmeste",
                "Подробнее тут: https://together.org",
                "Families", false, "40701810538000004466", "ПАО «Сбербанк России»", "SABRRUMM"
            )
        )
        org.add(
            Organization(
                6,
                "Благотворительный фонд «Edges»",
                "Помогаем детям, борющимся с тяжелыми заболеваниями, проводим научные исследования, поддерживаем медицинские учреждения и лечащихся детей.",
                "grani",
                "Подробнее тут: https://edgesfund.org",
                "Families", false, "40703810102500002323", "ТОЧКА ПАО БАНКА «ФК ОТКРЫТИЕ»", "JSNMRUMM"
            )
        )
        org.add(
            Organization(
                7,
                "Благотворительный фонд помощи онкологическим больным AdVita («For the sake of life»)",
                "Мы предоставляем помощь детям с онкологическими заболеваниями, поддерживаем семьи и организуем сборы средств для лечения.",
                "adVita",
                "Подробнее тут: https://advita.org",
                "Medical", false, "40703810055200000348", "Северо-Западный банк ПАО «Сбербанк России»", "SABRRU2PXXX"
            )
        )
        org.add(
            Organization(
                8,
                "Межрегиональная общественная благотворительная организация «National Center for Social Assistance»",
                "Мы оказываем помощь детям и семьям, оказавшимся в трудной жизненной ситуации, включая финансовую поддержку и помощь в лечении.",
                "cotcial_help",
                "Подробнее тут: https://socialhelp.org",
                "Medical", false, "Не требуется", "Не требуется", "Не требуется"
            )
        )
        org.add(
            Organization(
                9,
                "Сообщество доноров крови «DonorSearch»",
                "Мы объединяем доноров и организуем акции по сбору крови, направленные на помощь детям и взрослым с тяжелыми заболеваниями.",
                "donor_search",
                "Подробнее тут: https://donorsearch.org",
                "Medical", false, "40703810720000001947", "Название банка: ООО «Банк Точка»", "JSNMRUMMXXX"
            )
        )
        org.add(
            Organization(
                10,
                "Благотворительный фонд помощи бездомным животным «Totoshka»",
                "Помогаем бездомным животным, находим для них приют и поддержку, организуем кампании по сбору средств и акциях по спасению животных.",
                "totoshka",
                "Подробнее тут: https://totoshka.org",
                "Animal", false, "40703810204000000662", "СИБИРСКИЙ Ф-Л ПАО «ПРОМСВЯЗЬБАНК»", "PRMSRUMMNSB"
            )
        )
        org.add(
            Organization(
                11,
                "Приют для животных «The devoted heart»",
                "Мы обеспечиваем приют и заботу для бездомных животных, поддерживаем их здоровье и проводим акции для поиска новых владельцев.",
                "heart",
                "Подробнее тут: https://devotedheart.org",
                "Animal", false, "40703810655040000898", "СЕВЕРО-ЗАПАДНЫЙ БАНК ПАО СБЕРБАНК", "SABRRU2PXXX"
            )
        )
        org.add(
            Organization(
                12,
                "Приют для кошек «Tomas»",
                "Приют для кошек, где животные получают необходимую медицинскую помощь и заботу. Проводим кампании по усыновлению и сбору средств для нужд кошек.",
                "tomas",
                "Подробнее тут: https://tomascats.org",
                "Animal", false, "40703810204000000662", " СИБИРСКИЙ Ф-Л ПАО «ПРОМСВЯЗЬБАНК»", "PRMSRUMMNSB"
            )
        )
        if (org.isNotEmpty())
        {
            dbHelper.addOrganizations(org)
        }
        else
        {
            Toast.makeText(this, "Список заполнен", Toast.LENGTH_SHORT).show()
        }
        for (organization in org)
        {
            organization.favorite = dbHelper.isFavorite(organization.id)
        }

        orgAdapter = orgAdapter(org, this)
        orgList.layoutManager = LinearLayoutManager(this)
        orgList.adapter = orgAdapter

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener
        {
            override fun onQueryTextSubmit(query: String?): Boolean
            {
                return false
            }
            override fun onQueryTextChange(newText: String?): Boolean
            {
                orgAdapter.filter(newText ?: "")
                return true
            }
        })

        categorySpinner.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener
        {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long)
            {
                val selectedCategory = parent.getItemAtPosition(position).toString()
                orgAdapter.filterCategory(selectedCategory)
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        })
    }
}