WITH exam_results_cte AS (
select student_id, exam_id, score, ROW_NUMBER() OVER (partition by student_id order by score desc, exam_id asc) as rn from exam_results
)
select student_id, exam_id, score from exam_results_cte where rn = 1
order by student_id