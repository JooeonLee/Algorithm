-- 코드를 작성해주세요
# select 
#     count(*) as FISH_COUNT,
#     max(fi.LENGTH) as MAX_LENGTH,
#     fi.FISH_TYPE
# from FISH_INFO fi
# group by fi.FISH_TYPE 
# having avg(coalesce(fi.LENGTH, 10)) >= 33
# order by fi.FISH_TYPE asc;

with preprocessed as (
    select fish_type,
        case
            when length is null then 10
            when length < 10 then 10
            else length
        end as length
    from fish_info
),
average_table as (
    select fish_type, avg(length) as avg_len
    from preprocessed
    group by fish_type
    having avg_len >= 33
)

select count(fish_type) as fish_count, max(length) as max_length, fish_type
from fish_info join average_table using (fish_type)
group by fish_type
order by fish_type