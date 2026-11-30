-- 코드를 입력하세요
select
    ai.ANIMAL_ID,
    ai.NAME
from ANIMAL_INS ai
join ANIMAL_OUTS ao
    on ai.ANIMAL_ID = ao.ANIMAL_ID
where ao.DATETIME < ai.DATETIME
order by ai.DATETIME asc;
