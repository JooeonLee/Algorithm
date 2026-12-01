-- 코드를 작성해주세요
with cte1 as (
    select
        sum(case when CATEGORY = 'Front End' then CODE else 0 end) as FRONT_END_MASK,
        sum(case when NAME = 'Python' then CODE else 0 end) as PYTHON_MASK,
        sum(case when NAME = 'C#' then CODE else 0 end) as CSHARP_MASK
    from SKILLCODES
),
cte2 as (
    select
        case
            when (d.SKILL_CODE & c1.FRONT_END_MASK) != 0
             and (d.SKILL_CODE & c1.PYTHON_MASK) != 0 then 'A'
            when (d.SKILL_CODE & c1.CSHARP_MASK) != 0 then 'B'
            when (d.SKILL_CODE & c1.FRONT_END_MASK) != 0 then 'C'
        end as GRADE,
        d.ID,
        d.EMAIL
    from DEVELOPERS d
    cross join cte1 c1
)
select GRADE, ID, EMAIL
from cte2
where GRADE is not null
order by GRADE, ID;