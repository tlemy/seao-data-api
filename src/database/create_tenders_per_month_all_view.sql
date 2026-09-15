-- public.tenders_per_month_all source

CREATE OR REPLACE VIEW public.tenders_per_month_all
AS SELECT date_trunc('month'::text, start_date::timestamp with time zone) AS tender_date,
    count(id) AS count
   FROM tender
  GROUP BY (date_trunc('month'::text, start_date::timestamp with time zone))
  ORDER BY (date_trunc('month'::text, start_date::timestamp with time zone));