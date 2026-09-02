-- public.supplier_total_amount source

CREATE OR REPLACE VIEW public.supplier_total_amount
AS SELECT initcap(lower(s.seao_name::text)) AS supplier_name,
    sum(c.amount) AS amount
   FROM contract c
     JOIN award a ON c.award_seao_id::text = a.seao_id::text
     JOIN supplier s ON s.award_id = a.id
  GROUP BY s.seao_name
  ORDER BY (sum(c.amount)) DESC;