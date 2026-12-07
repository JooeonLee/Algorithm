select
    d.ID,
    d.EMAIL,
    d.FIRST_NAME,
    d.LAST_NAME
from DEVELOPERS d
where d.SKILL_CODE & (
    select sum(sc.CODE)
    from SKILLCODES sc
    where sc.NAME='Python' or sc.NAME='C#'
) != 0
order by d.ID asc;