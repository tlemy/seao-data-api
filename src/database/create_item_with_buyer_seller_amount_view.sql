-- public.items_with_buyer_seller_amount source

CREATE OR REPLACE VIEW public.item_with_buyer_seller_amount
AS SELECT i.class_id,
    i.class_desc,
    t.title,
    t.procurement_method,
    t.procurement_category,
    t.seao_status,
    initcap(lower(p.seao_name::text)) AS buyer,
    initcap(lower(s.seao_name::text)) AS seller,
    a.amount,
    a.start_date
   FROM item i
     JOIN tender t ON i.tender_id = t.id
     JOIN procuringentity p ON t.id = p.tender_id
     JOIN award a ON t.release_id = a.release_id
     JOIN supplier s ON s.award_id = a.id
  ORDER BY i.class_id;